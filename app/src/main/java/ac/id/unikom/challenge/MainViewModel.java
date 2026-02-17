package ac.id.unikom.challenge;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class MainViewModel extends ViewModel {

    // LiveData untuk diobservasi oleh View (Activity)
    private final MutableLiveData<String> kilometer = new MutableLiveData<>();
    private final MutableLiveData<String> centimeter = new MutableLiveData<>();

    public LiveData<String> getKilometer() {
        return kilometer;
    }

    public LiveData<String> getCentimeter() {
        return centimeter;
    }

    public void calculateLength(String meterInput) {
        if (meterInput == null || meterInput.isEmpty()) {
            meterInput = "0";
        }

        try {
            double meter = Double.parseDouble(meterInput);

            // Hitung dan update nilai LiveData
            double kmValue = meter / 1000;
            double cmValue = meter * 100;

            kilometer.setValue(String.valueOf(kmValue));
            centimeter.setValue(String.valueOf(cmValue));
        } catch (NumberFormatException e) {
            kilometer.setValue("0.0");
            centimeter.setValue("0.0");
        }
    }
}