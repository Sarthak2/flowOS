'use client';
import React from 'react';

/**
 * Toast UI component — full implementation in Session 4.
 */
export interface ToastProps {
  children?: React.ReactNode;
  className?: string;
}

export function Toast({ children, className }: ToastProps) {
  return <div className={className}>{children}</div>;
}
