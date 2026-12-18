package com.warone11.auth.service;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.warone11.auth.permissions.ProtectedAction;
import com.warone11.database.models.Role;
import com.warone11.database.models.Role.Permission;

public class PermissionService {
    private final Map<String, ProtectedAction> protectedActions;
    private final ObjectMapper mapper = new ObjectMapper();

    public PermissionService(){
        
        try (InputStream inputStream = getClass().getResourceAsStream("/data/permissions.json")) {
            if (inputStream == null) {
                throw new RuntimeException("Could not find data/permissions.json in resources");
            }
            
            // Read all bytes and convert to String using UTF-8
            String json = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            protectedActions = mapper.readValue(json,  new TypeReference<HashMap<String, ProtectedAction>>() {});
        } catch (Exception e) {
            throw new RuntimeException("An error occurred while reading permissions.json", e);
        }

        
    }
    public boolean isAllowed(String action, Role globalRole, Role serverRole){
        // Obtain the protected action from the map by its name
        ProtectedAction protectedAction = protectedActions.get(action);

        if(protectedAction==null)   throw new IllegalArgumentException("Action "+action+" does not exist");

        if(globalRole==null)        throw new IllegalArgumentException("Global role is null");

        // if user is administrator globally bypass the check
        if(globalRole.hasPermission(Permission.is_administrator)) return true;
        // if the action requires administrator permissions globally bypass the check and return false
        else if(protectedAction.globalAdministratorAction) return false; 
        
        if(serverRole!=null){
            // if user is administrator on the server bypass the check
            if(serverRole.hasPermission(Permission.is_administrator)) return true;
            // if the action requires administrator permissions on the server bypass the check and return false
            else if(protectedAction.serverAdministratorAction) return false;
            // if the user has all the required permissions for the action return true
            return 
                serverRole.hasAllPermissions(protectedAction.requiresAll) || 
                serverRole.hasAnyPermissions(protectedAction.requiresAny) ||
                (protectedAction.requiresAny.isEmpty() && protectedAction.requiresAll.isEmpty());
        }
        // if the user has all the required permissions for the action return true
        return 
                globalRole.hasAllPermissions(protectedAction.requiresAll) || 
                globalRole.hasAnyPermissions(protectedAction.requiresAny) ||
                (protectedAction.requiresAny.isEmpty() && protectedAction.requiresAll.isEmpty());
        
    }
    public boolean isAllowed(String action, Role role){
        return isAllowed(action,role,null);
    }
    public Map<String, ProtectedAction> getProtectedActions(){
        return new HashMap<>(protectedActions);
    }
}
