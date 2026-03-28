import { create } from 'zustand';
import { persist } from 'zustand/middleware';

interface OnboardingState {
  businessType: string | null;
  currentStep: number;
  answers: Record<string, unknown>;
  completed: boolean;
  setBusinessType: (type: string) => void;
  saveAnswer: (questionId: string, answer: unknown) => void;
  nextStep: () => void;
  reset: () => void;
}

/**
 * Zustand onboarding state — persisted to localStorage for cross-device resume.
 * Full implementation in Session 5.
 */
export const useOnboardingStore = create<OnboardingState>()(
  persist(
    (set) => ({
      businessType: null,
      currentStep: 0,
      answers: {},
      completed: false,
      setBusinessType: (type) => set({ businessType: type }),
      saveAnswer: (questionId, answer) =>
        set((state) => ({ answers: { ...state.answers, [questionId]: answer } })),
      nextStep: () => set((state) => ({ currentStep: state.currentStep + 1 })),
      reset: () => set({ businessType: null, currentStep: 0, answers: {}, completed: false }),
    }),
    { name: 'flowos-onboarding' }
  )
);
