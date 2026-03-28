'use client';
import React from 'react';

/**
 * Input UI component — full implementation in Session 4.
 */
export interface InputProps {
  children?: React.ReactNode;
  className?: string;
}

export function Input({ children, className }: InputProps) {
  return <div className={className}>{children}</div>;
}
