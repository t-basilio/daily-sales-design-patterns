package com.tbasilio;

import com.tbasilio.job.OrdersJob;
import com.tbasilio.repository.OrderRepository;
import com.tbasilio.subscriber.ShippingSubscriber;
import com.tbasilio.subscriber.BillingSubscriber;
import com.tbasilio.publisher.Publisher;
import com.tbasilio.publisher.CreatedOrdersPublisher;
import com.tbasilio.repository.OrderRepositoryImpl;
import com.tbasilio.subscriber.Subscriber;
import org.quartz.CronTrigger;
import org.quartz.JobDataMap;
import org.quartz.JobDetail;
import org.quartz.impl.StdSchedulerFactory;

import static org.quartz.CronScheduleBuilder.cronSchedule;
import static org.quartz.JobBuilder.newJob;
import static org.quartz.TriggerBuilder.newTrigger;

public class Main {

    public static void main(String[] args) throws Exception {

        Publisher publisher = CreatedOrdersPublisher.getInstance();

        Subscriber shippingSubscriber = new ShippingSubscriber(publisher);
        Subscriber billingSubscriber = new BillingSubscriber(publisher);

        OrderRepository repository = new OrderRepositoryImpl();

        var jobDataMap = new JobDataMap();
        var scheduler = StdSchedulerFactory.getDefaultScheduler();
        jobDataMap.put("repository", repository);
        jobDataMap.put("publisher", publisher);

        JobDetail job = newJob(OrdersJob.class)
                .setJobData(jobDataMap)
                .withIdentity("ordersJob", "ordersGroup")
                .build();

        CronTrigger trigger = newTrigger()
                .withIdentity("trigger1", "group1")
                .withSchedule(cronSchedule("0 * * * * ?"))
                .build();

        scheduler.scheduleJob(job, trigger);

        scheduler.start();

        Thread.sleep(200000);

        scheduler.shutdown(true);
    }
}
