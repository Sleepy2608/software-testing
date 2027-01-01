import { describe, it } from 'node:test';
import assert from 'node:assert/strict';
import {
  DEFAULT_PLANS,
  type PublicPlan,
  featuresForPlan,
  formatVnd,
  selectDisplayPlans,
} from '../app/lib/pricingPlans.ts';

describe('selectDisplayPlans', () => {
  it('keeps FREE, STANDARD, VIP from backend seeder in expected order', () => {
    const apiPlans: PublicPlan[] = [
      { id: 3, planCode: 'VIP', planName: 'Gói VIP', monthlyPrice: 399000, annualPrice: 3990000, status: 'ACTIVE' },
      { id: 2, planCode: 'STANDARD', planName: 'Gói Standard', monthlyPrice: 199000, annualPrice: 1990000, status: 'ACTIVE' },
      { id: 1, planCode: 'FREE', planName: 'Gói Miễn Phí', monthlyPrice: 0, annualPrice: 0, status: 'ACTIVE' },
    ];

    const selected = selectDisplayPlans(apiPlans);
    assert.deepEqual(selected.map((p) => p.planCode), ['FREE', 'STANDARD', 'VIP']);
  });

  it('supports legacy BASIC when STANDARD is absent', () => {
    const apiPlans: PublicPlan[] = [
      { id: 1, planCode: 'FREE', planName: 'Free', monthlyPrice: 0, annualPrice: 0, status: 'ACTIVE' },
      { id: 2, planCode: 'BASIC', planName: 'Basic', monthlyPrice: 99000, annualPrice: 990000, status: 'ACTIVE' },
      { id: 3, planCode: 'VIP', planName: 'VIP', monthlyPrice: 399000, annualPrice: 3990000, status: 'ACTIVE' },
    ];

    const selected = selectDisplayPlans(apiPlans);
    assert.deepEqual(selected.map((p) => p.planCode), ['FREE', 'BASIC', 'VIP']);
  });

  it('prefers STANDARD when both STANDARD and BASIC exist', () => {
    const apiPlans: PublicPlan[] = [
      { id: 1, planCode: 'FREE', planName: 'Free', monthlyPrice: 0, annualPrice: 0, status: 'ACTIVE' },
      { id: 2, planCode: 'BASIC', planName: 'Basic', monthlyPrice: 99000, annualPrice: 990000, status: 'ACTIVE' },
      { id: 3, planCode: 'STANDARD', planName: 'Standard', monthlyPrice: 199000, annualPrice: 1990000, status: 'ACTIVE' },
      { id: 4, planCode: 'VIP', planName: 'VIP', monthlyPrice: 399000, annualPrice: 3990000, status: 'ACTIVE' },
    ];

    const selected = selectDisplayPlans(apiPlans);
    assert.deepEqual(selected.map((p) => p.planCode), ['FREE', 'STANDARD', 'VIP']);
  });

  it('falls back to DEFAULT_PLANS when API returns empty or unknown codes', () => {
    assert.deepEqual(selectDisplayPlans([]), DEFAULT_PLANS);
  });
});

describe('featuresForPlan & formatVnd', () => {
  it('returns middle-tier features for both STANDARD and BASIC', () => {
    assert.deepEqual(featuresForPlan('STANDARD'), featuresForPlan('BASIC'));
    assert.ok(featuresForPlan('STANDARD').some((f) => f.includes('kho hàng')));
  });

  it('formats zero and positive VND values', () => {
    assert.equal(formatVnd(0), '0đ');
    assert.ok(formatVnd(199000).endsWith('đ'));
  });
});
