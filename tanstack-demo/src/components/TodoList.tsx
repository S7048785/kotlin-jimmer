import { getTodoAllQueryOptions } from "@/query-options/userQueryOptions";
import { useQuery } from "@tanstack/react-query";

export function TodoList() {
  const {
    data,
    isLoading,
    isError,
    error,
    isFetching, // 区分「第一次加载」和「后台重新获取」
  } = useQuery(getTodoAllQueryOptions());

  if (isLoading) return <div>首次加载中...</div>;
  if (isError) return <div>出错了！ {error?.message}</div>;

  console.log(data);
  return (
    <div className="">
      <ul>
        {data?.map((todo) => (
          <li key={todo.todoId}>{todo.title}</li>
        ))}
      </ul>
    </div>
  );
}
