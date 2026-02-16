package Prepration.LLD.StateDesignPattern;

public abstract class AtmStates {
    public void insertCoinState(String insertCoinState) {
    }
    public void selectOperationState(String selectOperationState) {
    }
    public abstract void withdrawCashState(String withdrawCashState);
}
