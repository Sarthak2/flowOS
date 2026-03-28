# FlowOS Master Spec

This file is the source of truth for all FlowOS development sessions.
The full FLOWOS_MASTER_SPEC.md will be placed here in the next step.

## Quick Reference

- **Session 1**: Scaffold (complete)
- **Session 2**: Database schema + RLS
- **Session 3**: Shared types + env validation
- **Session 4**: Auth + API bootstrap
- **Session 5**: Onboarding flow
- **Session 6**: Template engine + first workflow template
- **Session 7**: Connectors (Gmail, Twilio)
- **Session 8**: Workflow activation + Temporal
- **Session 9**: Webhook infrastructure
- **Session 10**: Dashboard + analytics
- **Session 11**: Billing + subscription
- **Session 12**: Agency tier

## Architecture

- **apps/web**: Next.js 14 frontend
- **apps/mobile**: React Native + Expo (Phase 3)
- **services/api**: Fastify API (port 3001)
- **services/worker**: Temporal worker (3 task queues)
- **services/webhook-receiver**: Inbound webhook handler (port 3002)
- **services/fan-out-worker**: Redis Stream → Temporal
- **services/analytics-consumer**: Execution events → Redis counters
- **services/worker-autoscaler**: Polls queue depth, scales Railway workers
- **services/send-time-optimiser**: Nightly best_send_hour computation
- **packages/db**: Prisma schema + client with RLS
- **packages/connectors**: Integration connector implementations
- **packages/personalisation**: Brand context + AI prompt building
- **packages/template-engine**: Workflow template loading + validation
- **packages/payload-guard**: Temporal 64KB payload enforcement
- **packages/shared-types**: All TypeScript types + Zod schemas
