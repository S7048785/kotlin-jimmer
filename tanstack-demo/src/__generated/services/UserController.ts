import type {Executor} from '../';
import type {Dynamic_Users} from '../model/dynamic/';
import type {ApiRes, UserLogin} from '../model/static/';

export class UserController {
    
    constructor(private executor: Executor) {}
    
    readonly allUser: () => Promise<
        ApiRes<ReadonlyArray<Dynamic_Users>>
    > = async() => {
        let _uri = '/user/all';
        return (await this.executor({uri: _uri, method: 'GET'})) as Promise<ApiRes<ReadonlyArray<Dynamic_Users>>>;
    }
    
    readonly login: (options: UserControllerOptions['login']) => Promise<
        ApiRes<string | undefined>
    > = async(options) => {
        let _uri = '/user/login';
        return (await this.executor({uri: _uri, method: 'POST', body: options.body})) as Promise<ApiRes<string | undefined>>;
    }
}

export type UserControllerOptions = {
    'allUser': {}, 
    'login': {
        readonly body: UserLogin
    }
}
