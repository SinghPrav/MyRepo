package Prepration.LLD.StateDesignPattern.states;

import Prepration.LLD.StateDesignPattern.AtmStates;

public class InsertCoinState extends AtmStates {
    @Override
    public void insertCoinState(String insertCoinState) {
        System.out.println("Insert Coin State: " + insertCoinState);
    }

    @Override
    public void withdrawCashState(String withdrawCashState) {

    }
}
