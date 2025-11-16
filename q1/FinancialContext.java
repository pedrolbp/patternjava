package q1;

import java.util.HashMap;
import java.util.Map;


public class FinancialContext {
    private final Map<String, Object> parameters = new HashMap<>();

    public void addParameter(String key, Object value) {
        parameters.put(key, value);
    }

    public Object getParameter(String key) {
        return parameters.get(key);
    }

    @Override
    public String toString() {
        return "FinancialContext{" +
                "parameters=" + parameters +
                '}';
    }
}