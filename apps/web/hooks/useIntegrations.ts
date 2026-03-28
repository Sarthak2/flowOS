import { useQuery } from '@tanstack/react-query';
import { api } from '../lib/api';

/**
 * TanStack Query hooks for integration data.
 * Full implementation in Session 7.
 */

export function useIntegrations() {
  return useQuery({
    queryKey: ['integrations'],
    queryFn: () => api.get('/api/v1/integrations'),
  });
}
