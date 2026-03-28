'use client';
import React from 'react';

/**
 * Badge UI component — full implementation in Session 4.
 */
export interface BadgeProps {
  children?: React.ReactNode;
  className?: string;
}

export function Badge({ children, className }: BadgeProps) {
  return <div className={className}>{children}</div>;
}
