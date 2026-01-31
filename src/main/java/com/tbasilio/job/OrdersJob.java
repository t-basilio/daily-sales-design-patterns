package com.tbasilio.job;

import com.tbasilio.publisher.Publisher;
import com.tbasilio.repository.OrderRepository;
import org.quartz.Job;
import org.quartz.JobExecutionContext;

public class OrdersJob implements Job {

    @Override
    public void execute(JobExecutionContext context) {
        var jobDataMap = context.getJobDetail().getJobDataMap();

        var repository = (OrderRepository) jobDataMap.get("repository");
        var publisher = (Publisher) jobDataMap.get("publisher");

        publisher.getNewOrders(repository.findAll());
    }
}
