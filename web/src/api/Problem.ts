export interface SearchParams{
  title: string | null;
  difficulty: number | null;
}

export interface JudgeConfig{
  timeLimit: number;
  memoryLimit: number;
}

export interface ProblemVO{
  id: string;
  title: string;
  description: string;
  difficulty: number;
  judgeConfig: JudgeConfig;
  inputDescription: string;
  outputDescription: string;
  sampleInput: string;
  sampleOutput: string;
  hint: string;
  submissionCount:number;
  acceptedCount: number;
}
