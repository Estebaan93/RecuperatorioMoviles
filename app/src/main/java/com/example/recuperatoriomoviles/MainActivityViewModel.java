package com.example.recuperatoriomoviles;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.recuperatoriomoviles.modelo.Conversor;

public class MainActivityViewModel extends AndroidViewModel {
  private MutableLiveData<String> mutableValorDolar;
  private MutableLiveData<String> mutableValorEuro;
  private MutableLiveData<Boolean> mutableDolarSeleccionado;
  public MutableLiveData<String> mutableResultado;

  public MutableLiveData<Boolean> mutableHabilitarDolar;
  public MutableLiveData<Boolean> mutableHabilitarEuro;

  public MainActivityViewModel(@NonNull Application application) {
    super(application);
  }


  public LiveData<Boolean> getMutableHabilitarDolar(){
    if(mutableHabilitarDolar==null){
      mutableHabilitarDolar= new MutableLiveData<>(true);
    }
    return mutableHabilitarDolar;
  }

  public LiveData<Boolean> getMutableHabilitarEuro(){
    if(mutableHabilitarEuro==null){
      mutableHabilitarEuro= new MutableLiveData<>(false);
    }
    return mutableHabilitarEuro;
  }

  public LiveData<Boolean> getMutableDolarSeleccionado(){
    if(mutableDolarSeleccionado==null){
      mutableDolarSeleccionado= new MutableLiveData<>(true);
    }
    return mutableDolarSeleccionado;
  }

  public LiveData<String> getMutableResultado(){
    if(mutableResultado==null){
      mutableResultado= new MutableLiveData<>();
    }
    return mutableResultado;
  }


  public void setValores(String dolar, String euro) {
    if (mutableValorDolar == null) mutableValorDolar = new MutableLiveData<>();
    if (mutableValorEuro == null) mutableValorEuro = new MutableLiveData<>();

    mutableValorDolar.setValue(dolar);
    mutableValorEuro.setValue(euro);
  }


  public void onRadioChanged(int checkedId) {
    if(mutableDolarSeleccionado== null) mutableDolarSeleccionado= new MutableLiveData<>();

    if (checkedId == R.id.rbDolarAEuro) {
      mutableDolarSeleccionado.setValue(true);
      mutableHabilitarDolar.setValue(true);
      mutableHabilitarEuro.setValue(false);
    } else if (checkedId == R.id.rbEuroADolar) {
      mutableDolarSeleccionado.setValue(false);
      mutableHabilitarDolar.setValue(false);
      mutableHabilitarEuro.setValue(true);
    }
  }

  //Conversion
  public void convertir(){
    try{
      if(Boolean.TRUE.equals(getMutableDolarSeleccionado().getValue())){
        double d= Double.parseDouble(mutableValorDolar.getValue());
        mutableResultado.setValue(Conversor.dolarAEuro(d)+"€");
      }else{
        double e= Double.parseDouble(mutableValorEuro.getValue());
        mutableResultado.setValue(Conversor.euroADolar(e)+"$");
      }
    }catch (Exception ex){
      mutableResultado.setValue("Error");
    }
  }


}
