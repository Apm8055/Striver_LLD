package StructuralPattern;

import java.util.HashMap;
import java.util.Map;

// 1. Common Subject Interface
interface DataService {
    String fetchData(String key);
}

// 2. Real Service (Expensive operation, e.g., DB or API call)
class RealDataService implements DataService {
    @Override
    public String fetchData(String key) {
        System.out.println("Fetching from database for key: " + key);
        return "Value_for_" + key;
    }
}

// 3. Caching Proxy
class CachingDataProxy implements DataService {
    private final DataService realService;
    private final Map<String, String> cache = new HashMap<>();

    public CachingDataProxy(DataService realService) {
        this.realService = realService;
    }

    @Override
    public String fetchData(String key) {
        if (cache.containsKey(key)) {
            System.out.println("Returning cached value for key: " + key);
            return cache.get(key);
        }
        String result = realService.fetchData(key);
        cache.put(key, result);
        return result;
    }
}

// 4. Client
public class Main5 {
    public static void main(String[] args) {
        DataService service = new CachingDataProxy(new RealDataService());
        System.out.println(service.fetchData("user_1")); // DB hit
        System.out.println(service.fetchData("user_1")); // Cache hit
    }
}

