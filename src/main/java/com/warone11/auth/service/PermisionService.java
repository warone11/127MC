package com.warone11.auth.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.warone11.auth.permissions.ProtectedAction;
import com.warone11.database.models.Role;
import com.warone11.database.models.Role.Permission;

public class PermisionService {
    private final Map<String, ProtectedAction> protectedActions;
    private final ObjectMapper mapper = new ObjectMapper();

    public PermisionService(){
        
        try{
            String json =Files.readString(Path.of("src","main","resources","data","permisions.json"));
            protectedActions = mapper.readValue(json,  new TypeReference<HashMap<String, ProtectedAction>>() {});
        }catch(IOException e){
            throw new RuntimeException("Could not read permisions.json"+e);
        }
        
    }
    public boolean isAllowed(String action, Role globaRole, Role serverRole){
        ProtectedAction protectedAction = protectedActions.get(action);
        if(protectedAction==null) throw new IllegalArgumentException("Action "+action+" does not exist");
        if(globaRole.hasPermission(Permission.is_administrator)) return true;
        if(serverRole!=null){
            if(serverRole.hasPermission(Permission.is_administrator)) return true;
            
        }

        
    }
    public boolean isAllowed(String action, Role role){
        return isAllowed(action,role,null);
    }
}
