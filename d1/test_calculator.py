from calculator import add, multiply, calculate_distance, jump_forward, jump_backwards, jump, Sprite


# add
def test_add_positive():
    assert add(12, 30) == 42

def test_add_negative():
    assert add(-9, -4) == -13

def test_add_zero():
    assert add(0, 17) == 17


# multiply
def test_multiply_positive():
    assert multiply(6, 9) == 54

def test_multiply_with_zero():
    assert multiply(15, 0) == 0

def test_multiply_negative():
    assert multiply(-4, 5) == -20


# calculate_distance
def test_calculate_distance():
    assert calculate_distance(Sprite(80), Sprite(30)) == 50

def test_calculate_distance_same_position():
    assert calculate_distance(Sprite(7), Sprite(7)) == 0


# jump_forward
def test_jump_forward_returns_new_distance():
    sprite = Sprite(20)
    assert jump_forward(sprite, 15) == 35

def test_jump_forward_updates_sprite():
    sprite = Sprite(20)
    jump_forward(sprite, 15)
    assert sprite.distance == 35


# jump_backwards
def test_jump_backwards_returns_new_distance():
    sprite = Sprite(60)
    assert jump_backwards(sprite, 25) == 35

def test_jump_backwards_updates_sprite():
    sprite = Sprite(60)
    jump_backwards(sprite, 25)
    assert sprite.distance == 35


# jump
def test_jump_positive_moves_forward():
    sprite = Sprite(100)
    jump(sprite, 20)
    assert sprite.distance == 120

def test_jump_negative_moves_backwards():
    sprite = Sprite(100)
    jump(sprite, -20)
    assert sprite.distance == 80


# test runner
if __name__ == "__main__":
    tests = [f for name, f in list(globals().items()) if name.startswith("test_") and callable(f)]
    passed = 0
    print()
    for test in tests:
        try:
            test()
            print(f"PASS  {test.__name__}")
            passed += 1
        except AssertionError:
            print(f"FAIL  {test.__name__}")
        except Exception as e:
            print(f"ERROR {test.__name__}: {type(e).__name__}: {e}")
    print(f"\n{passed}/{len(tests)} tests passed")