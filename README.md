```shell
artillery run  ./atillery/script.yml -o result.json && artillery report ./atillery/result.json
```

```
                           non-cache    cache 1회차   cache 2회차
http.codes.200: .......... 60750        60750        60750
http.downloaded_bytes: ... 121500       121500       121500
http.request_rate: ....... 1174/sec     968/sec      1217/sec
http.requests: ........... 60750        60750        60750
http.response_time:
  min: ................... 0            0            0
  max: ................... 1175         399          31
  mean: .................. 18.1         1.7          1.2
  median: ................ 3            1            1
  p95: ................... 102.5        5            3
  p99: ................... 295.9        8.9          5
http.response_time.2xx:
  min: ................... 0            0            0
  max: ................... 1175         399          31
  mean: .................. 18.1         1.7          1.2
  median: ................ 3            1            1         
  p95: ................... 102.5        5            3
  p99: ................... 295.9        8.9          5
http.responses: .......... 60750        60750        60750
vusers.completed: ........ 60750        60750        60750
vusers.created: .......... 60750        60750        60750     
vusers.created_by_name.0:  60750        60750        60750
vusers.failed: ........... 0            0            0
vusers.session_length:
  min: ................... 1.2          0.5          0.6
  max: ................... 1175.5       412.9        31.3
  mean: .................. 19.8         2.9          2.1
  median: ................ 4.2          2.1          1.8
  p95: ................... 104.6        6.5          4.3
  p99: ................... 301.9        11.8         6.8
```
