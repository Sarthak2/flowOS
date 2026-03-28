import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { api } from '../lib/api';

/**
 * TanStack Query hooks for workflow data.
 * Full implementation in Session 8.
 */

export function useWorkflowCatalog() {
  return useQuery({
    queryKey: ['workflows', 'catalog'],
    queryFn: () => api.get('/api/v1/workflows/catalog'),
  });
}

export function useWorkflowInstances() {
  return useQuery({
    queryKey: ['workflows', 'instances'],
    queryFn: () => api.get('/api/v1/workflows/instances'),
  });
}

export function useActivateWorkflow() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: ({ templateId, config }: { templateId: string; config: unknown }) =>
      api.post(`/api/v1/workflows/${templateId}/activate`, config),
    onSuccess: () => {
      void queryClient.invalidateQueries({ queryKey: ['workflows'] });
    },
  });
}
