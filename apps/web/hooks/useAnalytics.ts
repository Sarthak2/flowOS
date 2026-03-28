import { useQuery } from '@tanstack/react-query';
import { api } from '../lib/api';

/**
 * TanStack Query hooks for analytics data.
 * Full implementation in Session 10.
 */

export function useDashboardMetrics() {
  return useQuery({
    queryKey: ['analytics', 'dashboard'],
    queryFn: () => api.get('/api/v1/dashboard/metrics'),
    refetchInterval: 30_000, // Refresh every 30s
  });
}

export function useActivityFeed() {
  return useQuery({
    queryKey: ['analytics', 'activity-feed'],
    queryFn: () => api.get('/api/v1/dashboard/activity-feed'),
    refetchInterval: 10_000,
  });
}
