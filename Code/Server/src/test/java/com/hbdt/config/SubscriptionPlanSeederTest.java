package com.hbdt.config;

import com.hbdt.entity.SubscriptionPlan;
import com.hbdt.repository.SubscriptionPlanRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SubscriptionPlanSeederTest {

    @Mock
    private SubscriptionPlanRepository subscriptionPlanRepository;

    @Mock
    private FeatureEntitlementSeeder featureEntitlementSeeder;

    private SubscriptionPlanSeeder seeder;

    @BeforeEach
    void setUp() {
        seeder = new SubscriptionPlanSeeder(subscriptionPlanRepository, featureEntitlementSeeder);
    }

    @Test
    void createsActiveDefaultPlansThenMapsFeaturesWhenTableIsEmpty() {
        when(subscriptionPlanRepository.existsByPlanCodeIgnoreCase(any())).thenReturn(false);

        seeder.seed();

        ArgumentCaptor<SubscriptionPlan> captor = ArgumentCaptor.forClass(SubscriptionPlan.class);
        InOrder inOrder = inOrder(subscriptionPlanRepository, featureEntitlementSeeder);
        inOrder.verify(subscriptionPlanRepository, times(3)).save(captor.capture());
        inOrder.verify(featureEntitlementSeeder).run();

        assertThat(captor.getAllValues()).extracting(SubscriptionPlan::getPlanCode)
                .containsExactly("FREE", "STANDARD", "VIP");
        assertThat(captor.getAllValues())
                .allSatisfy(plan -> assertThat(plan.getStatus()).isEqualTo("ACTIVE"));
        assertThat(captor.getAllValues().get(0).getMonthlyPrice()).isZero();

        SubscriptionPlan vip = captor.getAllValues().get(2);
        assertThat(vip.getMonthlyPrice()).isEqualByComparingTo("399000");
        assertThat(vip.getAnnualPrice()).isEqualByComparingTo("4500000");
    }

    @Test
    void createsOnlyMissingPlansWhenSomeAlreadyExist() {
        when(subscriptionPlanRepository.existsByPlanCodeIgnoreCase("FREE")).thenReturn(false);
        when(subscriptionPlanRepository.existsByPlanCodeIgnoreCase("STANDARD")).thenReturn(true);
        when(subscriptionPlanRepository.existsByPlanCodeIgnoreCase("VIP")).thenReturn(true);

        seeder.seed();

        ArgumentCaptor<SubscriptionPlan> captor = ArgumentCaptor.forClass(SubscriptionPlan.class);
        verify(subscriptionPlanRepository, times(1)).save(captor.capture());
        assertThat(captor.getValue().getPlanCode()).isEqualTo("FREE");
        verify(featureEntitlementSeeder).run();
    }

    @Test
    void keepsExistingPlansUntouched() {
        when(subscriptionPlanRepository.existsByPlanCodeIgnoreCase(any())).thenReturn(true);

        seeder.seed();

        verify(subscriptionPlanRepository, never()).save(any());
        verify(featureEntitlementSeeder, never()).run();
    }
}
