package com.feng.trans.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feng.trans.entity.Account;

/**
 * (Account)表服务接口
 *
 * @author makejava
 * @since 2025-01-21 15:21:50
 */
public interface AccountService extends IService<Account> {

    void saveSimple1(Account account);

    void saveSimple2(Account account);

    void saveSimple3(Account account);

    void saveSimple4(Account account);

    void saveSimple5(Account account);
    void saveSimple6(Account account);

    void saveSimple7(Account account);
}

