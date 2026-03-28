'use client';
import React from 'react';

/**
 * Button UI component — full implementation in Session 4.
 */
export interface ButtonProps {
  children?: React.ReactNode;
  className?: string;
}

export function Button({ children, className }: ButtonProps) {
  return <div className={className}>{children}</div>;
}
