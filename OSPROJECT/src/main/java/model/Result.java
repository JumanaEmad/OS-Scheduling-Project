/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.List;

/**
 *
 * @author hp
 */
public class Result {
    public List<Process> processes;
    public List<String> ganttChart;
    public double avgWT; //average waiting time
    public double avgTAT; //average turnaround time
    public double avgRT; //average response time
}
