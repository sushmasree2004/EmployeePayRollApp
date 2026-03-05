package com.payroll.employeeRegistration;

/**
 * Session class introduces time-based state.
 */

public class Session 
{
    private String username;
    private long loginTime;
    private long timeoutMillis;

    public Session(String username) 
    {
        this.username = username;
        this.loginTime = System.currentTimeMillis();
        this.timeoutMillis = 5 * 60 * 1000; // 5 minutes
    }

    public boolean isExpired() 
    {
        long now = System.currentTimeMillis();
        return (now - loginTime) > timeoutMillis;
    }

    @Override
    public String toString() 
    {
        return "Session active for user: " + username;
    }
}
