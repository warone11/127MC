package com.warone11.auth.permissions;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.warone11.database.models.Role.Permission;

public class ProtectedAction {
    
    /** The user requires all of these permissions*/
    public Set<Permission> requiresAll=new HashSet<>();
    /** The user requires one of these permissions*/
    public Set<Permission> requiresAny=new HashSet<>();
    public boolean globalAdministratorAction;
    public boolean serverAdministratorAction;
}
