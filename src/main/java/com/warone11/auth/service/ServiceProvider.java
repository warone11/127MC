package com.warone11.auth.service;

public class ServiceProvider {
    public static SessionService sessionService = new SessionService();
    public static UserService userService= new UserService();
    public static PermissionService permissionService = new PermissionService();
}
