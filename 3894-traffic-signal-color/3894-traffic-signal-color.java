class Solution {
    public String trafficSignal(int timer) {
        int remainingSec = timer;
        String lightState = "Invalid";

        if (remainingSec == 0) {
            lightState = "Green";
        } else if (remainingSec == 30) {
            lightState = "Orange";
        } else if (remainingSec >= 31 && remainingSec <= 90) {
            lightState = "Red";
        }

        return lightState;
    }
}