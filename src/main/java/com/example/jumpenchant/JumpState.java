package com.example.jumpenchant;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.text.Text;

public final class JumpState {
    public record Entry(Text item, Text enchant) {}

    private static volatile int jumps = 0;
    private static volatile List<Entry> recent = List.of();

    private JumpState() {}

    public static int jumps() { return jumps; }

    public static int multiplier() { return 1 + jumps / 5; }

    public static List<Entry> recent() { return recent; }

    public static synchronized void reset() {
        jumps = 0;
        recent = List.of();
    }

    public static synchronized void push(Entry e) {
        jumps++;
        List<Entry> next = new ArrayList<>(recent);
        next.add(0, e);
        while (next.size() > 4) next.remove(next.size() - 1);
        recent = List.copyOf(next);
    }

    public static String roman(int n) {
        int[] v = {100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] s = {"C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < v.length; i++) {
            while (n >= v[i]) { n -= v[i]; sb.append(s[i]); }
        }
        return sb.toString();
    }
}
