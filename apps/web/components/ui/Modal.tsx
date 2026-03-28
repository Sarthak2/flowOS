'use client';
import React from 'react';

/**
 * Modal UI component — full implementation in Session 4.
 */
export interface ModalProps {
  children?: React.ReactNode;
  className?: string;
}

export function Modal({ children, className }: ModalProps) {
  return <div className={className}>{children}</div>;
}
