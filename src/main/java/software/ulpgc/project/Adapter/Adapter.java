package software.ulpgc.project.Adapter;

import io.javalin.http.Context;

public interface Adapter {
    void handle(Context context);

}
