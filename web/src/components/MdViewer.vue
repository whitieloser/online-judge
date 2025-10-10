<template>
  <Viewer :plugins="plugins" :value="value" readonly />
</template>

<script lang="ts" setup>
import gfm from "@bytemd/plugin-gfm";
import highlight from "@bytemd/plugin-highlight";
import { Viewer } from "@bytemd/vue-next";
import { defineProps, withDefaults } from "vue";

interface Props {
  value: string;
}

const props = withDefaults(defineProps<Props>(), {
  value: () => "",
});
const plugins = [
  gfm(),
  highlight(),
  // Add more plugins here
];
</script>

<style></style>
