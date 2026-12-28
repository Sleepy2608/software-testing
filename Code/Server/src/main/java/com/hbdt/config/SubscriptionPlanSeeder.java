package com.hbdt.config;

import com.hbdt.entity.SubscriptionPlan;
import com.hbdt.repository.SubscriptionPlanRepository;
import com.hbdt.seed.DataSeeder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Tạo các gói dịch vụ mặc định khi bảng subscription_plans còn trống.
 *
 * Bản deploy (Docker) không có thư mục seed/ nên SeedRestoreInitializer (order = 50)
 * không nạp được gói nào. Seeder này chạy ngay sau đó để người dùng vẫn chọn được gói.
 * Nếu bảng đã có dữ liệu thì giữ nguyên, không ghi đè cấu hình của Admin.
 */
@Component
public class SubscriptionPlanSeeder implements DataSeeder {

    private static final Logger logger = LoggerFactory.getLogger(SubscriptionPlanSeeder.class);
    private static final String ACTIVE = "ACTIVE";

    private final SubscriptionPlanRepository subscriptionPlanRepository;
    private final FeatureEntitlementSeeder featureEntitlementSeeder;

    public SubscriptionPlanSeeder(SubscriptionPlanRepository subscriptionPlanRepository,
                                  FeatureEntitlementSeeder featureEntitlementSeeder) {
        this.subscriptionPlanRepository = subscriptionPlanRepository;
        this.featureEntitlementSeeder = featureEntitlementSeeder;
    }

    @Override
    public int order() {
        return 60;
    }

    @Override
    public void seed() {
        int created = 0;
        created += createPlanIfMissing("FREE", "Gói Miễn Phí", "Dùng thử cơ bản cho cửa hàng mới", "0", "0");
        created += createPlanIfMissing("STANDARD", "Gói Standard", "Quản lý kho, công nợ và sổ kế toán", "199000", "1990000");
        created += createPlanIfMissing("VIP", "Gói Cao Cấp (VIP)", "Đầy đủ tính năng cao cấp & Trợ lý AI", "399000", "4500000");

        if (created == 0) {
            return;
        }
        logger.info("Đã khởi tạo {} gói dịch vụ mặc định còn thiếu", created);

        // FeatureEntitlementSeeder chạy trước khi có gói nên phải gán lại tính năng cho các gói vừa tạo
        featureEntitlementSeeder.run();
    }

    private int createPlanIfMissing(String code, String name, String description,
                                    String monthlyPrice, String annualPrice) {
        if (subscriptionPlanRepository.existsByPlanCodeIgnoreCase(code)) {
            return 0;
        }
        subscriptionPlanRepository.save(SubscriptionPlan.builder()
                .planCode(code)
                .planName(name)
                .description(description)
                .monthlyPrice(new BigDecimal(monthlyPrice))
                .annualPrice(new BigDecimal(annualPrice))
                .status(ACTIVE)
                .build());
        return 1;
    }
}
