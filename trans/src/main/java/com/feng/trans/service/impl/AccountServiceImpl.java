package com.feng.trans.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feng.trans.dao.AccountDao;
import com.feng.trans.entity.Account;
import com.feng.trans.service.AccountService;
import com.feng.trans.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

import javax.annotation.Resource;

/**
 * (Account)表服务实现类
 *
 * @author makejava
 * @since 2025-01-21 15:21:50
 */
@Service("accountService")
public class AccountServiceImpl extends ServiceImpl<AccountDao, Account> implements AccountService {
    @Resource
    private AccountDao accountDao;
    @Resource
    private UserService userService;
    @Resource
    private TransactionTemplate transactionTemplate;

    // 1.最基本的用法--声明式事务
    @Override
    @Transactional
    public void saveSimple1(Account account) {
        System.out.println("【需要插入的数据】：" + account);
        accountDao.insert(account);
        throw new RuntimeException("抛出异常额~~~");
    }

    // 2.外层函数声明式事务， 内层没有
    @Override
    @Transactional
    public void saveSimple2(Account account) {
        System.out.println("【需要插入的数据】：" + account);
        fun1(account);
        throw new RuntimeException("抛出异常额~~~");
    }

    public void fun1(Account account) {
        accountDao.insert(account);
    }

    // 3.外层没有，内层有
    @Override
    public void saveSimple3(Account account) {
        System.out.println("【需要插入的数据】：" + account);
        fun2(account);
        throw new RuntimeException("抛出异常额~~~");
    }
    @Transactional
    public void fun2(Account account) {
        accountDao.insert(account);
    }

    // 4.不同类中的方法声明式事务, 外层没有注解
    @Override
    public void saveSimple4(Account account) {
        accountDao.insert(account);
        userService.updateByUserId(account.getUid());
        throw new RuntimeException("抛出异常额~~~不同类中");
    }

    // 5.编程式事务-1
    @Override
    public void saveSimple5(Account account) {
        Boolean execute = transactionTemplate.execute((status) -> {
            try {
                accountDao.insert(account);
                int i = 1 / 0;
            } catch (Exception e) {
                System.out.println("手动捕获异常~~~");
                status.setRollbackOnly(); // 回滚--手动控制
                return false;
            }
            return true;
        });
        System.out.println("execute = " + execute);
    }

    // 6.编程式事务嵌套问题
    @Override
    public void saveSimple6(Account account) {
        Boolean execute = transactionTemplate.execute((status) -> {
            try {
                accountDao.insert(account);
                userService.updateByUserId1(account.getUid());
                //int i = 1 / 0;
            } catch (Exception e) {
                System.out.println("手动捕获异常~~~666");
                status.setRollbackOnly(); // 回滚--手动控制
                return false;
            }
            return true;
        });
        System.out.println("execute = " + execute);
    }

    @Override
    @Transactional
    public void saveSimple7(Account account) {
        Integer uid = account.getUid();
        int i = 1 / uid;
        accountDao.insert(account);
    }
}

