import {defineStore} from "pinia";
import {ref} from "vue";


export const useLayoutsStore = defineStore('layoutState', () => {
  const state =  ref<string>("basic");

  function setLayout(value: string) {
    state.value = value;
  }
  return {state, setLayout}
}, {
  persist: true
})
