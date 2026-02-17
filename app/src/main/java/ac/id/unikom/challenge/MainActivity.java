package ac.id.unikom.challenge;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    private EditText meter;
    private EditText kilometer;
    private EditText centimeter;
    private MainViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi ViewModel
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        initView();
        observeViewModel();
    }

    private void observeViewModel() {
        // Mengamati perubahan data di ViewModel
        viewModel.getCentimeter().observe(this, cmValue -> {
            centimeter.setText(cmValue);
        });

        viewModel.getKilometer().observe(this, kmValue -> {
            kilometer.setText(kmValue);
        });
    }

    private void initView() {
        meter = findViewById(R.id.meter);
        kilometer = findViewById(R.id.kilometer);
        centimeter = findViewById(R.id.centimeter);

        meter.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {}

            @Override
            public void afterTextChanged(Editable editable) {
                // Kirim input ke ViewModel untuk diproses
                viewModel.calculateLength(editable.toString());
            }
        });
    }
}