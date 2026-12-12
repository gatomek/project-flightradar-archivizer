# Setup

## Tower

## Global prerequisites

* docker context `docker-on-tower` prepared on local machine with docker agent

```sh
docker context create docker-on-tower --docker host=tcp://tower:2375
```

### Setup DB

```sh
docker --context docker-on-tower compose --file remote-ansible.yml run --rm --build logsaver-setup-db
```

### Allow remote access to DB

```sh
docker --context docker-on-tower compose --file remote-ansible.yml run --rm --build logsaver-allow-access-db
```


### Forbid remote access to DB

```sh
docker --context docker-on-tower compose --file remote-ansible.yml run --rm --build logsaver-forbid-access-db
```


### Setup application on castle

```sh
docker --context docker-on-tower compose --file remote-ansible.yml run --rm --build logsaver-setup-app
```
