import type {Executor} from '../';
import type {TodosDto} from '../model/dto/';
import type {ApiRes, TodoInput} from '../model/static/';

export class TodoController {
    
    constructor(private executor: Executor) {}
    
    readonly addTodo: (options: TodoControllerOptions['addTodo']) => Promise<
        ApiRes<TodosDto['TodoController/TodoItem']>
    > = async(options) => {
        let _uri = '/todo/';
        return (await this.executor({uri: _uri, method: 'POST', body: options.body})) as Promise<ApiRes<TodosDto['TodoController/TodoItem']>>;
    }
    
    readonly deleteTodo: (options: TodoControllerOptions['deleteTodo']) => Promise<
        ApiRes<string | undefined>
    > = async(options) => {
        let _uri = '/todo/';
        _uri += encodeURIComponent(options.id);
        return (await this.executor({uri: _uri, method: 'DELETE'})) as Promise<ApiRes<string | undefined>>;
    }
    
    readonly findAll: () => Promise<
        ApiRes<ReadonlyArray<TodosDto['TodoController/TodoItem']>>
    > = async() => {
        let _uri = '/todo/all';
        return (await this.executor({uri: _uri, method: 'GET'})) as Promise<ApiRes<ReadonlyArray<TodosDto['TodoController/TodoItem']>>>;
    }
    
    readonly updateTodo: (options: TodoControllerOptions['updateTodo']) => Promise<
        void
    > = async(options) => {
        let _uri = '/todo/';
        _uri += encodeURIComponent(options.id);
        return (await this.executor({uri: _uri, method: 'PUT', body: options.body})) as Promise<void>;
    }
}

export type TodoControllerOptions = {
    'findAll': {}, 
    'addTodo': {
        readonly body: TodoInput
    }, 
    'deleteTodo': {
        readonly id: number
    }, 
    'updateTodo': {
        readonly id: number, 
        readonly body: TodoInput
    }
}
