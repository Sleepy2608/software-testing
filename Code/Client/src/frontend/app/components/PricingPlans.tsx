'use client';

import Link from 'next/link';
import { useEffect, useState } from 'react';
import { CheckCircle, ShieldCheck, RefreshCw } from 'lucide-react';
import {
  DEFAULT_PLANS,
  type PublicPlan,
  featuresForPlan,
  formatVnd,
  selectDisplayPlans,
} from '../lib/pricingPlans';

const API_BASE = (process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080').replace(/\/+$/, '');

export default function PricingPlans() {
  const [plans, setPlans] = useState<PublicPlan[]>(DEFAULT_PLANS);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetch(`${API_BASE}/api/public/subscription-plans`)
      .then(async (response) => {
        if (!response.ok) throw new Error('Cannot load plans');
        const payload = await response.json();
        const fetched: PublicPlan[] = payload.data || [];
        setPlans(selectDisplayPlans(fetched));
      })
      .catch(() => {
        // Fallback to default 3 plans on error
        setPlans(DEFAULT_PLANS);
      })
      .finally(() => setLoading(false));
  }, []);

  if (loading) {
    return (
      <div className="flex h-48 items-center justify-center text-sm text-zinc-400">
        <RefreshCw className="mr-2 h-4 w-4 animate-spin" /> Đang tải bảng giá...
      </div>
    );
  }

  return (
    <div className="grid grid-cols-1 gap-6 sm:gap-8 md:grid-cols-3 max-w-6xl mx-auto items-stretch">
      {plans.map((plan) => {
        const code = plan.planCode.toUpperCase();
        const featured = code === 'VIP';
        const isFree = code === 'FREE';

        return (
          <article
            key={plan.id || plan.planCode}
            className={`flex h-full flex-col justify-between rounded-3xl p-6 sm:p-8 transition-all duration-300 hover:-translate-y-2 select-none ${
              featured
                ? 'border-2 border-white bg-white text-zinc-950 shadow-2xl hover:shadow-white/20'
                : 'border border-zinc-700 bg-zinc-900/90 text-white backdrop-blur-md hover:border-zinc-500 hover:shadow-xl'
            }`}
            style={{ userSelect: 'none' }}
          >
            <div>
              {featured && (
                <span className="mb-4 inline-block rounded-full bg-zinc-950 px-3.5 py-1 text-[10px] sm:text-xs font-black uppercase tracking-wider text-white shadow-xs">
                  Đề xuất
                </span>
              )}
              <h3 className="text-xl sm:text-2xl font-bold tracking-tight">
                {code === 'VIP' ? 'Gói VIP' : plan.planName}
              </h3>
              <p className={`mt-1 min-h-10 text-xs sm:text-sm ${featured ? 'text-zinc-600' : 'text-zinc-400'}`}>
                {plan.description || 'Gói dịch vụ dành cho hộ kinh doanh'}
              </p>

              <div className="mt-6">
                <span className="text-3xl sm:text-4xl font-extrabold">
                  {formatVnd(plan.monthlyPrice)}
                </span>
                <span className={`text-xs sm:text-sm ${featured ? 'text-zinc-600' : 'text-zinc-400'}`}> /tháng</span>
              </div>
              
              <p className={`mt-2 text-xs ${featured ? 'text-zinc-500' : 'text-zinc-500'}`}>
                {isFree
                  ? 'Gói miễn phí vĩnh viễn'
                  : `${formatVnd(plan.annualPrice)} khi thanh toán theo năm`}
              </p>

              <ul className={`mt-7 space-y-3.5 text-xs sm:text-sm font-medium ${featured ? 'text-zinc-800' : 'text-zinc-200'}`}>
                {featuresForPlan(code).map((feature) => (
                  <li key={feature} className="flex items-center gap-3">
                    {featured ? (
                      <ShieldCheck className="h-4 w-4 sm:h-5 sm:w-5 flex-shrink-0 text-zinc-950" />
                    ) : (
                      <CheckCircle className="h-4 w-4 sm:h-5 sm:w-5 flex-shrink-0 text-zinc-100" />
                    )}
                    <span>{feature}</span>
                  </li>
                ))}
              </ul>
            </div>

            <Link
              href="/register"
              className={`mt-8 block w-full rounded-xl px-4 py-3 text-center text-sm font-bold transition-all duration-200 active:scale-95 hover:scale-[1.02] ${
                featured
                  ? 'bg-zinc-950 text-white shadow-md hover:bg-zinc-800'
                  : 'border border-zinc-600 bg-zinc-800 text-white hover:bg-zinc-700'
              }`}
            >
              Đăng ký {code === 'VIP' ? 'Gói VIP' : plan.planName}
            </Link>
          </article>
        );
      })}
    </div>
  );
}
