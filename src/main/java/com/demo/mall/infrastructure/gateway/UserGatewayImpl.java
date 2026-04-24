package com.demo.mall.infrastructure.gateway;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.demo.mall.domain.gateway.UserGateway;
import com.demo.mall.domain.model.User;
import com.demo.mall.infrastructure.entity.UserEntity;
import com.demo.mall.infrastructure.mapper.UserMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class UserGatewayImpl implements UserGateway {

    private final UserMapper userMapper;

    public UserGatewayImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public User findByUsername(String username) {
        UserEntity entity = userMapper.selectOne(new LambdaQueryWrapper<UserEntity>()
                .eq(UserEntity::getUsername, username));
        return toDomain(entity);
    }

    @Override
    public User findById(Long userId) {
        return toDomain(userMapper.selectById(userId));
    }

    @Override
    public Long save(User user) {
        UserEntity entity = new UserEntity();
        BeanUtils.copyProperties(user, entity);
        userMapper.insert(entity);
        return entity.getId();
    }

    private User toDomain(UserEntity entity) {
        if (entity == null) {
            return null;
        }
        User user = new User();
        BeanUtils.copyProperties(entity, user);
        return user;
    }
}
