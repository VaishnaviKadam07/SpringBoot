package com.marvellous.dependancyinjection;

import org.springframework.stereotype.Component;

@Component
public class HDD
{
    public String HDDDisplay()
    {
        return"HardDisk is of 512 GB";
    }
}
