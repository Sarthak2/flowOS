import type { ReactNode } from 'react';

export default function DashboardLayout({ children }: { children: ReactNode }) {
  return (
    <div className="min-h-screen bg-gray-50">
      <nav>{/* Stub — sidebar navigation */}</nav>
      <main>{children}</main>
    </div>
  );
}
