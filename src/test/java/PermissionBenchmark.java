
import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.UUID;

import com.warone11.database.models.Role;
import com.warone11.database.models.Role.Permission;



public class PermissionBenchmark {
    public static void main(String[] args) {
        Role testRole1 = new Role(UUID.randomUUID(),"testRole1",false,LocalDateTime.now(),EnumSet.range(Permission.can_start, Permission.can_use_console));
    }
}
