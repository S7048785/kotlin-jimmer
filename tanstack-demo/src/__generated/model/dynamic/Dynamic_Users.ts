/**
 * Entity for table "users"
 */
export interface Dynamic_Users {
    readonly userId?: number;
    readonly username?: string;
    readonly password?: string;
    readonly email?: string | undefined;
    readonly createdAt?: string | undefined;
}
