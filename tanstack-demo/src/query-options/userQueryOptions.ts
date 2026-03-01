import { api } from "@/ApiInstance";

export const getTodoAllQueryOptions = () => {
  return {
    queryKey: ["todo/all"], // 必须！缓存的唯一标识
    queryFn: fetchTodos,
    // staleTime: 30_000,          // 可覆盖默认值（30秒）
  };
};
async function fetchTodos() {
  const res = await api.todoController.findAll();
  return res.data;
}
