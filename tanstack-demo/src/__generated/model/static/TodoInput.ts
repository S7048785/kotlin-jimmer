/**
 * Entity for table "todos"
 */
export interface TodoInput {
    readonly title: string;
    readonly description?: string | undefined;
    readonly completed?: number | undefined;
    readonly priority?: string | undefined;
    readonly dueDate?: string | undefined;
}
