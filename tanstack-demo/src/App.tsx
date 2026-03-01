import { useState } from "react";
import reactLogo from "./assets/react.svg";
import viteLogo from "/vite.svg";
import "./App.css";
import { ModeToggle } from "./components/mode-toggle";
import { TodoList } from "./components/TodoList";
import { useQuery } from "@tanstack/react-query";
import request from "./lib/request";
import type { AxiosError } from "axios";
function App() {
  const { isLoading, isError, error, data, status } = useQuery({
    queryKey: ["todos"],
    queryFn: async () => {
      const res = await request("http://localhost:8080/todo/all");
      return res.data;
    },
  });
  return (
    <div className="">
      <div className="flex">
        <h2 className="flex-1">用户列表（TanStack Query版）</h2>
        <div className="ml-auto">
          <button className="" onClick={() => {}}>
            登录
          </button>
          <ModeToggle />
        </div>
      </div>
      <div className="">
        {isLoading && <div>Loading...</div>}
        {isError && <div>Error: {(error as AxiosError)?.response?.status}</div>}
        {data && (
          <div>
            {data.map((item: any) => (
              <div key={item.id}>{item.title}</div>
            ))}
          </div>
        )}
      </div>
      {/* <TodoList /> */}
    </div>
  );
}

export default App;
