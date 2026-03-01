import type {Executor} from './';
import {TodoController, UserController} from './services/';

export class Api {
    
    readonly todoController: TodoController
    
    readonly userController: UserController
    
    constructor(executor: Executor) {
        this.todoController = new TodoController(executor);
        this.userController = new UserController(executor);
    }
}