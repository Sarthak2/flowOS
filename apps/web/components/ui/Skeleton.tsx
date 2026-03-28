'use client';
import React from 'react';

/**
 * Skeleton UI component — full implementation in Session 4.
 */
export interface SkeletonProps {
  children?: React.ReactNode;
  className?: string;
}

export function Skeleton({ children, className }: SkeletonProps) {
  return <div className={className}>{children}</div>;
}
