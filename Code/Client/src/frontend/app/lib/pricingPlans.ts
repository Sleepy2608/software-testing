export interface PublicPlan {
  id: number;
  planCode: string;
  planName: string;
  monthlyPrice: number;
  annualPrice: number;
  description?: string;
  status: string;
}

export const DEFAULT_PLANS: PublicPlan[] = [
  {
    id: 1,
    planCode: 'FREE',
    planName: 'Gói Miễn Phí',
    monthlyPrice: 0,
    annualPrice: 0,
    description: 'Dùng thử cơ bản',
    status: 'ACTIVE',
  },
  {
    id: 2,
    planCode: 'STANDARD',
    planName: 'Gói Standard',
    monthlyPrice: 199000,
    annualPrice: 1990000,
    description: 'Quản lý kho, công nợ và sổ kế toán',
    status: 'ACTIVE',
  },
  {
    id: 3,
    planCode: 'VIP',
    planName: 'Gói VIP',
    monthlyPrice: 399000,
    annualPrice: 3990000,
    description: 'Đầy đủ sức mạnh AI & Kế toán tự động',
    status: 'ACTIVE',
  },
];

const TIER_ORDER: Record<string, number> = {
  FREE: 0,
  STANDARD: 1,
  BASIC: 1,
  VIP: 2,
};

export function selectDisplayPlans(fetched: PublicPlan[]): PublicPlan[] {
  const hasStandard = fetched.some((p) => p.planCode?.toUpperCase() === 'STANDARD');
  const filtered = fetched.filter((p) => {
    const code = p.planCode?.toUpperCase() ?? '';
    if (!(code in TIER_ORDER)) return false;
    // Prefer STANDARD when both STANDARD and legacy BASIC exist in the database.
    if (code === 'BASIC' && hasStandard) return false;
    return true;
  });

  if (filtered.length === 0) {
    return DEFAULT_PLANS;
  }

  return [...filtered].sort((a, b) => {
    const aOrder = TIER_ORDER[a.planCode.toUpperCase()] ?? 99;
    const bOrder = TIER_ORDER[b.planCode.toUpperCase()] ?? 99;
    return aOrder - bOrder;
  });
}

export function formatVnd(value: number): string {
  if (!value || value === 0) return '0đ';
  return `${Number(value).toLocaleString('vi-VN')}đ`;
}

export function featuresForPlan(code: string): string[] {
  const c = code.toUpperCase();
  if (c === 'VIP') {
    return [
      'Tất cả tính năng của Gói Standard',
      'Trợ lý AI thông minh (đọc đơn, phân tích)',
      'Quản lý Sổ kế toán tự động',
      'Không giới hạn số lượng khách hàng',
    ];
  }
  if (c === 'STANDARD' || c === 'BASIC') {
    return [
      'Tất cả tính năng của Gói Miễn Phí',
      'Quản lý kho hàng & nhân viên',
      'Quản lý công nợ & tạo báo cáo',
      'Quản lý thuế',
      'Quản lý nhiều khách hàng hơn',
    ];
  }
  return [
    'Quản lý sản phẩm & danh mục',
    'Quản lý đơn hàng',
    'Quản lý khách hàng',
  ];
}
