<script setup lang="ts">
import { onMounted, onBeforeUnmount, ref, watch, computed } from 'vue';
import { message } from 'ant-design-vue';
import { CopyOutlined } from '@ant-design/icons-vue';
import * as monaco from 'monaco-editor';
import type { ProblemVO } from '@/api/Problem.ts';
import { ProblemApi } from '@/api/ProblemApi.ts';

// 通过 props 接收路由传递的数据
interface Props {
  id: string;
  problemData: ProblemVO | null;
}

const props = defineProps<Props>();

const editorContainer = ref<HTMLElement | null>(null);
let editor: monaco.editor.IStandaloneCodeEditor | null = null;

// 复制功能
const copyToClipboard = async (text: string, type: string) => {
  try {
    await navigator.clipboard.writeText(text);
    message.success(`${type}已复制到剪贴板`);
  } catch (err) {
    message.error('复制失败，请手动复制');
  }
};

// 难度标签配置
const difficultyConfig = computed(() => {
  const difficulty = props.problemData?.difficulty ?? 0;
  const configs = [
    {
      color: 'green',
      text: '简单',
      bgClass: 'bg-emerald-50',
      textClass: 'text-emerald-700',
      borderClass: 'border-emerald-200'
    },
    {
      color: 'orange',
      text: '中等',
      bgClass: 'bg-amber-50',
      textClass: 'text-amber-700',
      borderClass: 'border-amber-200'
    },
    {
      color: 'red',
      text: '困难',
      bgClass: 'bg-rose-50',
      textClass: 'text-rose-700',
      borderClass: 'border-rose-200'
    },
  ];
  return configs[difficulty] || configs[0];
});

// 语言选择
const selectedLanguage = ref<'cpp' | 'java' | 'python'>('cpp');

// 提交状态
const submitting = ref(false);

// 语言选项
const languageOptions = [
  { value: 'cpp', label: 'C++' },
  { value: 'java', label: 'Java' },
  { value: 'python', label: 'Python' },
];

// 各语言的模板代码
const codeTemplates = {
  cpp: `#include <iostream>
using namespace std;

int main() {
    // 在这里编写你的代码

    return 0;
}`,
  java: `public class Main {
    public static void main(String[] args) {
        // 在这里编写你的代码

    }
}`,
  python: `def main():
    # 在这里编写你的代码
    pass

if __name__ == "__main__":
    main()`,
};

// 语言映射到 Monaco Editor 的语言标识
const monacoLanguageMap = {
  cpp: 'cpp',
  java: 'java',
  python: 'python',
};

onMounted(() => {
  // 初始化编辑器
  if (editorContainer.value) {
    editor = monaco.editor.create(editorContainer.value, {
      value: codeTemplates[selectedLanguage.value],
      language: monacoLanguageMap[selectedLanguage.value],
      theme: 'vs-dark',
      automaticLayout: true,
      fontSize: 14,
      minimap: { enabled: true },
      scrollBeyondLastLine: false,
    });
  }
});

onBeforeUnmount(() => {
  editor?.dispose();
});

// 监听语言切换
watch(selectedLanguage, (newLang) => {
  if (editor) {
    const currentCode = editor.getValue();
    const templateCode = codeTemplates[newLang];

    // 如果当前代码是模板代码，则切换到新语言的模板
    const isTemplateCode = Object.values(codeTemplates).some(
      (template) => currentCode.trim() === template.trim()
    );

    if (isTemplateCode || !currentCode.trim()) {
      editor.setValue(templateCode);
    }

    // 更新编辑器语言
    monaco.editor.setModelLanguage(editor.getModel()!, monacoLanguageMap[newLang]);
  }
});

const handleSubmit = async () => {
  if (!editor) {
    message.error('编辑器未初始化');
    return;
  }

  const code = editor.getValue();
  if (!code.trim()) {
    message.warning('请输入代码');
    return;
  }

  if (!props.problemData?.id) {
    message.error('题目信息未加载');
    return;
  }

  try {
    submitting.value = true;
    const result = await ProblemApi.doProblem({
      problemId: props.problemData.id,
      code: code,
      language: selectedLanguage.value,
    });

    message.success(`提交成功！`);
  } catch (error: any) {
    message.error(error.message || '提交失败，请稍后重试');
  } finally {
    submitting.value = false;
  }
};
</script>

<template>
  <div class="w-full h-full flex gap-5 p-5 bg-gray-50/30">
    <!-- 题目内容卡片 -->
    <div class="problem-card w-1/2 h-full flex flex-col bg-white rounded-xl shadow-sm border border-gray-100 overflow-hidden">
      <!-- 标题区域 -->
      <div class="problem-header px-6 py-5 border-b border-gray-100 bg-gradient-to-r from-white to-gray-50/50">
        <div class="flex items-center gap-3 mb-3">
          <h1 class="text-2xl font-bold text-gray-800 leading-tight">
            {{ props.problemData?.title || '加载中...' }}
          </h1>
        </div>
        <div class="flex items-center gap-3">
          <span
            v-if="props.problemData"
            :class="[
              'px-3 py-1 rounded-full text-xs font-semibold border',
              difficultyConfig.bgClass,
              difficultyConfig.textClass,
              difficultyConfig.borderClass
            ]"
          >
            {{ difficultyConfig.text }}
          </span>
          <!-- 限制条件标签 -->
          <div class="flex items-center gap-3 ml-auto text-xs">
            <div class="flex items-center gap-1.5 px-3 py-1.5 bg-blue-50 text-blue-700 rounded-lg border border-blue-100">
              <svg class="w-3.5 h-3.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
              <span class="font-medium">时间限制：{{ props.problemData?.judgeConfig?.timeLimit || 0 }} ms</span>
            </div>
            <div class="flex items-center gap-1.5 px-3 py-1.5 bg-purple-50 text-purple-700 rounded-lg border border-purple-100">
              <svg class="w-3.5 h-3.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 3v2m6-2v2M9 19v2m6-2v2M5 9H3m2 6H3m18-6h-2m2 6h-2M7 19h10a2 2 0 002-2V7a2 2 0 00-2-2H7a2 2 0 00-2 2v10a2 2 0 002 2zM9 9h6v6H9V9z" />
              </svg>
              <span class="font-medium">空间限制：{{ props.problemData?.judgeConfig?.memoryLimit || 0 }} MB</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 内容区域 -->
      <div class="flex-1 overflow-y-auto px-6 py-5 custom-scrollbar">
        <template v-if="props.problemData">
          <div class="space-y-4">
            <!-- 题目描述卡片 -->
            <a-card
              size="small"
              class="problem-section-card shadow-sm"
              :bordered="true"
            >
              <template #title>
                <div class="flex items-center gap-2">
                  <span class="w-1 h-4 bg-blue-500 rounded-full"></span>
                  <span class="text-sm font-semibold text-gray-800">题目描述</span>
                </div>
              </template>
              <div class="text-sm text-gray-700 leading-relaxed whitespace-pre-wrap">
                {{ props.problemData.description }}
              </div>
            </a-card>

            <!-- 输入描述卡片 -->
            <a-card
              size="small"
              class="problem-section-card shadow-sm"
              :bordered="true"
            >
              <template #title>
                <div class="flex items-center gap-2">
                  <span class="w-1 h-4 bg-green-500 rounded-full"></span>
                  <span class="text-sm font-semibold text-gray-800">输入描述</span>
                </div>
              </template>
              <div class="text-sm text-gray-700 leading-relaxed whitespace-pre-wrap">
                {{ props.problemData.inputDescription }}
              </div>
            </a-card>

            <!-- 输出描述卡片 -->
            <a-card
              size="small"
              class="problem-section-card shadow-sm"
              :bordered="true"
            >
              <template #title>
                <div class="flex items-center gap-2">
                  <span class="w-1 h-4 bg-orange-500 rounded-full"></span>
                  <span class="text-sm font-semibold text-gray-800">输出描述</span>
                </div>
              </template>
              <div class="text-sm text-gray-700 leading-relaxed whitespace-pre-wrap">
                {{ props.problemData.outputDescription }}
              </div>
            </a-card>

            <!-- 样例卡片 -->
            <a-card
              size="small"
              class="problem-section-card shadow-sm"
              :bordered="true"
            >
              <template #title>
                <div class="flex items-center gap-2">
                  <span class="w-1 h-4 bg-purple-500 rounded-full"></span>
                  <span class="text-sm font-semibold text-gray-800">样例</span>
                </div>
              </template>
              <div class="space-y-4">
                <!-- 样例输入 -->
                <div class="group">
                  <div class="flex items-center justify-between mb-2">
                    <span class="text-xs font-semibold text-gray-600 uppercase tracking-wide">输入</span>
                    <button
                      @click="copyToClipboard(props.problemData?.sampleInput || '', '样例输入')"
                      class="flex items-center gap-1.5 px-2.5 py-1 text-xs text-gray-500 hover:text-blue-600 hover:bg-blue-50 rounded-md transition-all duration-200"
                    >
                      <CopyOutlined class="text-xs" />
                      <span>复制</span>
                    </button>
                  </div>
                  <pre class="bg-gradient-to-br from-gray-50 to-gray-100/50 px-4 py-3 rounded-lg border border-gray-200 text-xs font-mono text-gray-800 overflow-x-auto leading-relaxed shadow-sm">{{ props.problemData.sampleInput }}</pre>
                </div>

                <!-- 样例输出 -->
                <div class="group">
                  <div class="flex items-center justify-between mb-2">
                    <span class="text-xs font-semibold text-gray-600 uppercase tracking-wide">输出</span>
                    <button
                      @click="copyToClipboard(props.problemData?.sampleOutput || '', '样例输出')"
                      class="flex items-center gap-1.5 px-2.5 py-1 text-xs text-gray-500 hover:text-blue-600 hover:bg-blue-50 rounded-md transition-all duration-200"
                    >
                      <CopyOutlined class="text-xs" />
                      <span>复制</span>
                    </button>
                  </div>
                  <pre class="bg-gradient-to-br from-gray-50 to-gray-100/50 px-4 py-3 rounded-lg border border-gray-200 text-xs font-mono text-gray-800 overflow-x-auto leading-relaxed shadow-sm">{{ props.problemData.sampleOutput }}</pre>
                </div>
              </div>
            </a-card>

            <!-- 提示卡片 -->
            <a-card
              v-if="props.problemData.hint"
              size="small"
              class="problem-section-card shadow-sm"
              :bordered="true"
            >
              <template #title>
                <div class="flex items-center gap-2">
                  <span class="w-1 h-4 bg-yellow-500 rounded-full"></span>
                  <span class="text-sm font-semibold text-gray-800">提示</span>
                </div>
              </template>
              <div class="text-sm text-gray-700 leading-relaxed whitespace-pre-wrap bg-yellow-50/30 p-3 rounded-lg">
                {{ props.problemData.hint }}
              </div>
            </a-card>
          </div>
        </template>
        <template v-else>
          <div class="flex items-center justify-center h-full">
            <a-spin size="large" tip="加载题目信息..." />
          </div>
        </template>
      </div>
    </div>

    <!-- 代码编辑器卡片 -->
    <div class="editor-card w-1/2 h-full flex flex-col bg-white rounded-xl shadow-sm border border-gray-100 overflow-hidden">
      <!-- 编辑器头部 -->
      <div class="editor-header px-5 py-3.5 border-b border-gray-100 bg-gradient-to-r from-white to-gray-50/50">
        <div class="flex items-center gap-3">
          <span class="text-sm text-gray-600">选择语言：</span>
          <a-select
            v-model:value="selectedLanguage"
            :options="languageOptions"
            size="small"
            class="w-28"
          />
        </div>
      </div>

      <!-- 编辑器区域 -->
      <div ref="editorContainer" class="flex-1 overflow-hidden"></div>

      <!-- 提交按钮区域 -->
      <div class="submit-area px-5 py-3.5 border-t border-gray-100 bg-gray-50/50 flex items-center justify-end">
        <a-button
          type="primary"
          size="large"
          :loading="submitting"
          :disabled="submitting"
          @click="handleSubmit"
          class="px-8 h-10 rounded-lg shadow-sm hover:shadow-md transition-all duration-200"
        >
          <span class="font-medium">{{ submitting ? '提交中...' : '提交代码' }}</span>
        </a-button>
      </div>
    </div>
  </div>
</template>

<style scoped>
/* 自定义滚动条样式 */
.custom-scrollbar::-webkit-scrollbar {
  width: 6px;
}

.custom-scrollbar::-webkit-scrollbar-track {
  background: transparent;
}

.custom-scrollbar::-webkit-scrollbar-thumb {
  background: #cbd5e1;
  border-radius: 3px;
  transition: background 0.2s;
}

.custom-scrollbar::-webkit-scrollbar-thumb:hover {
  background: #94a3b8;
}

/* 平滑滚动 */
.custom-scrollbar {
  scroll-behavior: smooth;
}

/* 代码块字体优化 */
pre {
  font-family: 'Consolas', 'Monaco', 'Courier New', monospace;
}

/* 按钮悬浮效果优化 */
button {
  user-select: none;
}

/* Section 动画 */
section {
  animation: fadeInUp 0.4s ease-out;
}

@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}
</style>
