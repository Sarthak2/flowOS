'use client';
import React from 'react';

/**
 * Card UI component — full implementation in Session 4.
 */
export interface CardProps {
  children?: React.ReactNode;
  className?: string;
}

export function Card({ children, className }: CardProps) {
  return <div className={className}>{children}</div>;
}
