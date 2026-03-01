export type TodosDto = {
    'TodoController/TodoItem': {
        readonly todoId: number;
        readonly title: string;
        readonly description?: string | undefined;
        readonly completed?: number | undefined;
        readonly priority?: string | undefined;
        readonly dueDate?: string | undefined;
    }
}
