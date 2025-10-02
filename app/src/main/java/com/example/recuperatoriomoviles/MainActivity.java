package com.example.recuperatoriomoviles;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.recuperatoriomoviles.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
  private ActivityMainBinding binding;
  private MainActivityViewModel vm;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    binding= ActivityMainBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());


    //
    vm= new ViewModelProvider(this).get(MainActivityViewModel.class);

    vm.getMutableResultado().observe(this, r-> binding.txtResultado.setText(r));


    vm.getMutableHabilitarDolar().observe(this,enabled -> binding.eTDolar.setEnabled(enabled));
    vm.getMutableHabilitarEuro().observe(this, enabled -> binding.eTEuro.setEnabled(enabled));


    binding.rgOpciones.setOnCheckedChangeListener((group, checkeId)->
            vm.onRadioChanged(checkeId)
            );


    binding.btnConvertir.setOnClickListener(v ->{
      vm.setValores(
              binding.eTDolar.getText().toString(),
              binding.eTEuro.getText().toString()
      );
      vm.convertir();
    });


  }


}