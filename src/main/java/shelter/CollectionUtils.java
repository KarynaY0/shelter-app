package shelter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

public final class CollectionUtils {

    private CollectionUtils() {
    }

    public static <T> List<T> filter(Collection<T> items, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    public static <T> List<T> sortedBy(Collection<T> items, Comparator<T> comparator) {
        List<T> copy = new ArrayList<>(items);
        copy.sort(comparator);
        return copy;
    }

    public static <T> double average(Collection<T> items, ToIntFunction<T> property) {
        if (items.isEmpty()) {
            return 0.0;
        }
        long sum = 0;
        for (T item : items) {
            sum += property.applyAsInt(item);
        }
        return (double) sum / items.size();
    }

    public static <T> Optional<T> max(Collection<T> items, Comparator<T> comparator) {
        T best = null;
        for (T item : items) {
            if (best == null || comparator.compare(item, best) > 0) {
                best = item;
            }
        }
        return Optional.ofNullable(best);
    }

    public static <T, K> Map<K, Long> countBy(Collection<T> items, Function<T, K> classifier) {
        Map<K, Long> counts = new LinkedHashMap<>();
        for (T item : items) {
            counts.merge(classifier.apply(item), 1L, Long::sum);
        }
        return counts;
    }
}
