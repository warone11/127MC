
import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.UUID;

import com.warone11.auth.service.PermissionService;
import com.warone11.auth.service.ServiceProvider;
import com.warone11.database.models.Role;
import com.warone11.database.models.Role.Permission;



public class PermissionBenchmark {
    public static void main(String[] args) {
        Role testRole1 = new Role(UUID.randomUUID(),"testRole1",false,LocalDateTime.now(),EnumSet.range(Permission.can_start, Permission.can_use_console));
        PermissionService permissionService = ServiceProvider.permissionService;
        String[] actions = permissionService.getProtectedActions().keySet().toArray(new String[0]);
        int count = 100_000;
        int warmupRuns = 5;
        int measureRuns = 10;

        // Warmup runs to let the JIT compiler optimize the code
        for (int w = 0; w < warmupRuns; w++) {
            int dummy = 0;
            for (int i = 0; i < count; i++) {
                for (String action : actions) {
                    // Consume the result to prevent Dead Code Elimination
                    if (permissionService.isAllowed(action, testRole1)) {
                        dummy++;
                    }
                }
            }
            System.out.println("Warmup " + w + " finished. Dummy: " + dummy);
        }

        // Actual measurement
        long start = System.nanoTime();
        int totalChecks = 0;
        for (int i = 0; i < count; i++) {
            for (String action : actions) {
                if (permissionService.isAllowed(action, testRole1)) {
                    totalChecks++;
                }
            }
        }
        long end = System.nanoTime();

        float totalMs = (float) (end - start) / 1_000_000f;
        float msPerCheck = totalMs / (count * actions.length);

        System.out.println("Time taken: " + totalMs + " ms");
        System.out.println("Total successful checks: " + totalChecks);
        System.out.println("Time per check: " + msPerCheck + " ms");
        

    }
}
